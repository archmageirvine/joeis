package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a219.A219640;

/**
 * A261095 First differences of A219640: a(n) = A219640(n+1) - A219640(n).
 * @author Gregory Morse
 */
public class A261095 extends LambdaSequence {

  /** Construct the sequence. */
  public A261095() {
    this(DirectSequence.forceCreate(0, new A219640()));
  }

  private A261095(final DirectSequence a219640) {
    super(0, n -> a219640.a(Z.valueOf(n).add(1)).subtract(a219640.a(Z.valueOf(n))));
  }
}
