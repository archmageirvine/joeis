package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a344.A344005;
import irvine.oeis.a345.A345992;

/**
 * A402588 a(n) = gcd(n+1, A344005(n)) - gcd(n, A344005(n)), where A344005(n) is the smallest positive m such that n divides the oblong number m*(m+1).
 * @author Gregory Morse
 */
public class A402588 extends LambdaSequence {

  /** Construct the sequence. */
  public A402588() {
    this(DirectSequence.create(new A344005()), DirectSequence.forceCreate(1, new A345992()));
  }

  private A402588(final DirectSequence a344005, final DirectSequence a345992) {
    super(1, n ->
      Functions.GCD.z(Z.valueOf(n).add(1), a344005.a(Z.valueOf(n))).subtract(a345992.a(Z.valueOf(n))));
  }
}
