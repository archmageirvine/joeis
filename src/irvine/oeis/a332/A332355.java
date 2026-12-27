package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332355 Main diagonal of A332354.
 * @author Gregory Morse
 */
public class A332355 extends LambdaSequence {

  protected A332355(final LambdaTriangle triangle) {
    super(triangle.getOffset(), n -> triangle.a(n, n));
  }

  /** Construct the sequence. */
  public A332355() {
    this(new A332354());
  }
}
