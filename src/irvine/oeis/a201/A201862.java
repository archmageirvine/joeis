package irvine.oeis.a201;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a216.A216078;
import irvine.oeis.a216.A216332;

/**
 * A201862 Number of ways to place k nonattacking bishops on an n X n board, sum over all k&gt;=0.
 * @author Gregory Morse
 */
public class A201862 extends LambdaSequence {

  /** Construct the sequence. */
  public A201862() {
    this(DirectSequence.create(new A216078()), DirectSequence.forceCreate(1, new A216332()));
  }

  private A201862(final DirectSequence a216078, final DirectSequence a216332) {
    super(0, n -> a216078.a(Z.valueOf(n).add(1)).multiply(a216332.a(Z.valueOf(n).add(1))));
  }
}
