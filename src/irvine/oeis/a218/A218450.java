package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218450 Number of digits of n plus number of digits of n equal to 1, 2, 4, or 8.
 * @author Gregory Morse
 */
public class A218450 extends LambdaSequence {

  /** Construct the sequence. */
  public A218450() {
    super(1, n -> {
      final String s = n.toString();
      return Z.valueOf(s.length() + s.chars().filter(c -> "1248".indexOf(c) >= 0).count());
    });
  }
}
