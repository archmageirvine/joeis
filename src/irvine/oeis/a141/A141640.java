package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A141640 Additive nonprimes: odd sum of digits is a nonprime.
 * @author Gregory Morse
 */
public class A141640 extends FilterSequence {

  /** Construct the sequence. */
  public A141640() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).isOdd() && (!Functions.DIGIT_SUM.z(10, n).isProbablePrime()));
  }
}
