package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A303701 Number of distinct letters in the (American) English name of n, excluding spaces and hyphens.
 * @author Gregory Morse
 */
public class A303701 extends LambdaSequence {

  /** Construct the sequence. */
  public A303701() {
    super(0, n -> Z.valueOf(English.SINGLETON.toRawText(Math.toIntExact(n)).chars().distinct().count()));
  }
}
