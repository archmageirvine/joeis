package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001187;
import irvine.oeis.a094.A094594;

/**
 * A401184 Total number of unordered pairs of vertices not connected by an edge in all connected labeled graphs on n vertices.
 * @author Gregory Morse
 */
public class A401184 extends LambdaSequence {

  /** Construct the sequence. */
  public A401184() {
    this(DirectSequence.create(new A001187()), DirectSequence.forceCreate(1, new A094594()));
  }

  private A401184(final DirectSequence a001187, final DirectSequence a094594) {
    super(1, n ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO).multiply(a001187.a(Z.valueOf(n)))
        .subtract(a094594.a(Z.valueOf(n))));
  }
}
