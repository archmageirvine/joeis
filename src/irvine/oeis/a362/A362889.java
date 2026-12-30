package irvine.oeis.a362;

import irvine.oeis.a364.A364154;

/**
 * A362889 a(n) = n for n &lt;= 2. Let i = a(n-2), j = a(n-1), q = gpf(i*j) = prime(s), and k = product of all distinct primes &lt; q which do not divide i*j. For n &gt; 2 a(n) is the least novel multiple of either k (if k is not the empty product), or of prime(s+1) if it is.
 * @author Gregory Morse
 */
public class A362889 extends A364154 {

  /** Construct the sequence. */
  public A362889() {
    super(true, true);
  }
}
