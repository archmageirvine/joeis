package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006995;

/**
 * A206913 Greatest binary palindrome &lt;= n; the binary palindrome floor function.
 * @author Gregory Morse
 */
public class A206913 extends LambdaSequence {

  /** Construct the sequence. */
  public A206913() {
    this(DirectSequence.forceCreate(1, new A006995()), DirectSequence.forceCreate(0, new A206915()));
  }

  private A206913(final DirectSequence a006995, final DirectSequence a206915) {
    super(0, n -> a006995.a(a206915.a(Z.valueOf(n))));
  }
}
