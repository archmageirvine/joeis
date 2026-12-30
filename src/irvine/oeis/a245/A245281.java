package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A245281 a(1)=2; for n &gt; 1, a(n) is the least positive integer not occurring earlier that shares a digit and a factor with a(n-1).
 * @author Gregory Morse
 */
public class A245281 extends MexSequence {

  /** Construct the sequence. */
  public A245281() {
    super(1, (s, n) -> s.mex(k -> !k.gcd(s.previous()).equals(Z.ONE) && (Functions.SYNDROME.i(k) & Functions.SYNDROME.i(s.previous())) != 0), "2");
  }
}
