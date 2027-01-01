package irvine.oeis.a384;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A384094 Numbers whose square has digit sum 9 and no trailing zero.
 * @author Gregory Morse
 */
public class A384094 extends FilterSequence {

  /** Construct the sequence. */
  public A384094() {
    super(1, new A000027(), n -> n.mod(10) != 0 && Functions.DIGIT_SUM.l(n.square()) == 9);
  }
}
