package irvine.oeis.a384;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A384774
 * @author Gregory Morse
 */
public class A384774 extends LambdaSequence {

  /** Construct the sequence. */
  public A384774() {
    super(1, n -> Z.valueOf(Josephus.firstRank(Math.toIntExact(n), k -> 4)));
  }
}
