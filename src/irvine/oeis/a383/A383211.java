package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a246.A246547;

/**
 * A383211 Numbers of the form p^e where p is prime and e &gt; 1 is squarefree.
 * @author Gregory Morse
 */
public class A383211 extends FilterSequence {

  /** Construct the sequence. */
  public A383211() {
    super(1, new A246547(), k -> k.isPower() != null && Functions.MOBIUS.i(k.auxiliary()) != 0);
  }
}
