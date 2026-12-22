package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A127252 Sequence composed of 1 and -1 with the -1's occurring at odious indexed positions given by A091855.
 * @author Gregory Morse
 */
public class A127252 extends LambdaSequence {

  /** Construct the sequence. */
  public A127252() {
    super(0, n ->
      (Functions.VALUATION.z(Z.valueOf(n),
        Z.TWO).isEven() && Z.valueOf(Z.valueOf(n).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count()).isOdd()) ? Z.valueOf(-1) : Z.ONE);
  }
}
