package irvine.oeis.a206;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006995;

/**
 * A206919 Sum of binary palindromes &lt;= n.
 * @author Gregory Morse
 */
public class A206919 extends LambdaSequence {

  /** Construct the sequence. */
  public A206919() {
    this(DirectSequence.forceCreate(1, new A006995()), DirectSequence.create(new A206913()), DirectSequence.forceCreate(0, new A206915()));
  }

  private A206919(final DirectSequence a006995, final DirectSequence a206913, final DirectSequence a206915) {
    super(0, n ->
      Integers.SINGLETON.sum(1, a206915.a(a206913.a(Z.valueOf(n))).longValueExact(),
        k -> a006995.a(Z.valueOf(k))));
  }
}
