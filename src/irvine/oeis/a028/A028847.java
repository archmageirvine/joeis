package irvine.oeis.a028;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.Quasiorders;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A028847 Number of composite labeled topologies on n points.
 * @author Gregory Morse
 */
public class A028847 extends Sequence2 {

  private final ArrayList<Set<Graph>> mOrders = new ArrayList<>();
  private final boolean mPosets;
  private final boolean mConnected;
  private final boolean mLabeled;
  private final boolean mPrime;
  private int mN = 1;

  /**
   * Construct a sequence of finite topologies.
   * @param posets restrict to T0 spaces
   * @param connected restrict to connected spaces
   * @param labeled count labeled spaces
   * @param prime count prime rather than composite spaces
   */
  protected A028847(final boolean posets, final boolean connected, final boolean labeled, final boolean prime) {
    mPosets = posets;
    mConnected = connected;
    mLabeled = labeled;
    mPrime = prime;
    mOrders.add(Collections.singleton(GraphFactory.createDigraph(0)));
  }

  /** Construct the sequence. */
  public A028847() {
    this(false, false, true, false);
  }

  private Set<Graph> orders(final int n) {
    while (mOrders.size() <= n) {
      mOrders.add(Quasiorders.extend(mOrders.get(mOrders.size() - 1), mPosets));
    }
    return mOrders.get(n);
  }

  private Z count(final Set<Graph> orders) {
    Z sum = Z.ZERO;
    for (final Graph g : orders) {
      if (!mConnected || Quasiorders.isConnected(g)) {
        sum = sum.add(mLabeled ? Quasiorders.labelings(g) : Z.ONE);
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    // The specialization quasiorder of a product is the product order.
    final Set<Graph> products = new HashSet<>();
    for (int d = 2; d * d <= mN; ++d) {
      if (mN % d == 0) {
        for (final Graph a : orders(d)) {
          for (final Graph b : orders(mN / d)) {
            products.add(Quasiorders.product(a, b));
          }
        }
      }
    }
    final Z composite = count(products);
    return mPrime ? count(orders(mN)).subtract(composite) : composite;
  }
}
