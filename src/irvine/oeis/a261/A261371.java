package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A261371 Prime numbers that sum to a prime when added to their digital root.
 * @author Gregory Morse
 */
public class A261371 extends FilterSequence {

  /** Construct the sequence. */
  public A261371() {
    super(1, new A000040(), p -> p.add(Functions.DIGIT_SUM_ROOT.z(p)).isProbablePrime());
  }
}
