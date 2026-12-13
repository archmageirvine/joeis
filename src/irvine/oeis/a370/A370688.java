package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.UnionSequence;

/**
 * A370688 Numbers k such that A052410(k) = A010888(k).
 * @author Gregory Morse
 */
public class A370688 extends PrependSequence {

  /** Construct the sequence. */
  public A370688() {
    // The possible prime bases are 2, 5 and 7; their orders mod 9
    // are 6, 6 and 3. The other cases are 0, 1, 3 and 6.
    super(1, new UnionSequence(
      new PrependSequence(new LambdaSequence(n -> Z.TWO.pow(6 * n + 7)), 2, 3, 6),
      new LambdaSequence(n -> Z.FIVE.pow(6 * n + 1)),
      new LambdaSequence(n -> Z.SEVEN.pow(3 * n + 1))), 0, 1);
  }
}
