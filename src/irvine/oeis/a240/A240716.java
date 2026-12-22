package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A240716 Both 1 + 6 n and 6 + 35 n are prime.
 * @author Gregory Morse
 */
public class A240716 extends FilterSequence {

  /** Construct the sequence. */
  public A240716() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(6).add(1).isProbablePrime() && n.multiply(35).add(6).isProbablePrime());
  }
}
