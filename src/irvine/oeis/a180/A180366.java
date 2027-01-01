package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A180366 Numbers k such that 0 &lt; A000203(k)-k-1 &lt; k.
 * @author Gregory Morse
 */
public class A180366 extends FilterSequence {

  /** Construct the sequence. */
  public A180366() {
    super(1, new A002808(), k -> Functions.SIGMA1.z(k).compareTo(k.multiply2()) <= 0);
  }
}
