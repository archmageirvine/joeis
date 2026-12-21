package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A216155 Numbers n such that floor(sqrt(n + n^3)) = 1 + floor(sqrt(n^3)) = 1 + A000093(n).
 * @author Gregory Morse
 */
public class A216155 extends FilterSequence {

  /** Construct the sequence. */
  public A216155() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(n.pow(3)).sqrt().subtract(n.pow(3).sqrt()).equals(Z.valueOf(1)));
  }
}
