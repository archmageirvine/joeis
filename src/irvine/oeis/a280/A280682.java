package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A280682 Integers m such that floor(sqrt(m)) is even.
 * @author Gregory Morse
 */
public class A280682 extends FilterSequence {

  /** Construct the sequence. */
  public A280682() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> n.sqrt().isEven());
  }
}
