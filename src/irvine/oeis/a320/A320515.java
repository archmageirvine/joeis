package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A320515 Squarefree k &gt; 1 with sigma(sigma(k)) &lt; 2*k + 1.
 * @author Gregory Morse
 */
public class A320515 extends FilterSequence {

  /** Construct the sequence. */
  public A320515() {
    super(1, new A005117(), n -> !n.isOne() && Functions.SIGMA.z(Functions.SIGMA.z(n)).compareTo(n.multiply2()) <= 0);
  }
}
