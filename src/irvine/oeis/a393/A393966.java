package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A393966 Numbers k which are not divisible by their digital root A010888(k).
 * @author Gregory Morse
 */
public class A393966 extends FilterSequence {

  /** Construct the sequence. */
  public A393966() {
    super(1, new A000027(), k -> k.mod(Functions.DIGIT_SUM_ROOT.i(k)) != 0);
  }
}
