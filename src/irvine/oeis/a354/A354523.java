package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a231.A231169;

/**
 * A354523 Number of distinct letters in the English word for n that can also be found in the English word for n+1.
 * @author Gregory Morse
 */
public class A354523 extends LambdaSequence {

  /** Construct the sequence. */
  public A354523() {
    super(0, n -> Z.valueOf(Integer.bitCount(A231169.mask(Math.toIntExact(n)) & A231169.mask(Math.toIntExact(n + 1)))));
  }
}
