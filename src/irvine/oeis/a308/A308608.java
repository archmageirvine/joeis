package irvine.oeis.a308;

import java.util.Arrays;
import java.util.Collections;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a307.A307223;

/**
 * A308608 For any n &gt; 0 and k &gt;= 0, let w_n(k) be the number of ways to write k as a sum of distinct divisors of n; a(n) = max_{k &gt;= 0} w_n(k).
 * @author Gregory Morse
 */
public class A308608 extends LambdaSequence {

  /** Construct the sequence. */
  public A308608() {
    super(1, n -> Collections.max(Arrays.asList(A307223.counts(n))));
  }
}
