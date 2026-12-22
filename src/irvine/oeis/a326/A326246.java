package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a016.A016098;

/**
 * A326246 Number of crossing, capturing set partitions of {1..n}.
 * @author Gregory Morse
 */
public class A326246 extends LambdaSequence {

  /** Construct the sequence. */
  public A326246() {
    this(DirectSequence.forceCreate(0, new A016098()), DirectSequence.create(new A326245()));
  }

  private A326246(final DirectSequence a016098, final DirectSequence a326245) {
    super(0, n -> a016098.a(Z.valueOf(n)).subtract(a326245.a(Z.valueOf(n))));
  }
}
