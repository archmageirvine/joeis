package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006125;

/**
 * A326279 Number of labeled n-vertex simple graphs containing either a crossing or a nesting pair of edges.
 * @author Gregory Morse
 */
public class A326279 extends LambdaSequence {

  /** Construct the sequence. */
  public A326279() {
    this(DirectSequence.create(new A006125()), DirectSequence.forceCreate(0, new A326244()));
  }

  private A326279(final DirectSequence a006125, final DirectSequence a326244) {
    super(0, n -> a006125.a(Z.valueOf(n)).subtract(a326244.a(Z.valueOf(n))));
  }
}
