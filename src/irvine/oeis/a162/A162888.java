package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a064.A064455;
import irvine.oeis.a141.A141468;

/**
 * A162888 An alternating sum of the first n nonprimes.
 * @author Gregory Morse
 */
public class A162888 extends LambdaSequence {

  /** Construct the sequence. */
  public A162888() {
    this(DirectSequence.forceCreate(1, new A064455()), DirectSequence.forceCreate(1, new A141468()));
  }

  private A162888(final DirectSequence a064455, final DirectSequence a141468) {
    super(1, n -> a064455.a(a141468.a(Z.valueOf(n)).add(1)));
  }
}
