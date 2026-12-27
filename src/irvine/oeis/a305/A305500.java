package irvine.oeis.a305;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a357.A357211;

/**
 * A305500 a(n) = (-1) * j((1 + sqrt(-A003173(n+2)))/2).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A305500 extends FiniteSequence {

  /** Construct the sequence. */
  public A305500() {
    super(1, FINITE, new int[0]);
    final A357211 roots = new A357211();
    for (int k = 3; k <= roots.size(); ++k) {
      add(roots.a(k).pow(3).negate());
    }
  }
}
