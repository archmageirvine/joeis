package irvine.oeis.a327;

import irvine.factor.util.ArithmeticDerivativePreimage;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

/**
 * A327975 Breadth-first reading of the subtree rooted at 5 of the tree where each parent node is the arithmetic derivative (A003415) of all its children.
 * @author Gregory Morse
 */
public class A327975 extends Sequence1 {

  private final ArrayDeque<Z> mQueue = new ArrayDeque<>();

  protected A327975(final int root) {
    mQueue.add(Z.valueOf(root));
  }

  /** Construct the sequence. */
  public A327975() {
    this(5);
  }

  @Override
  public Z next() {
    final Z n = mQueue.poll();
    if (n != null) {
      final ArrayList<Z> children = new ArrayList<>();
      ArithmeticDerivativePreimage.search(n, Z.ZERO, n.square().shiftRight(2), children::add);
      Collections.sort(children);
      mQueue.addAll(children);
    }
    return n;
  }
}
