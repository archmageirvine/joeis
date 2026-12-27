package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001228;

/**
 * A174848 Squarefree kernels of orders of sporadic simple groups.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A174848 extends FiniteSequence {

  /** Construct the sequence. */
  public A174848() {
    super(1, FINITE, new int[0]);
    final A001228 orders = new A001228();
    Z order;
    while ((order = orders.next()) != null) {
      add(Functions.RAD.z(order));
    }
  }
}
