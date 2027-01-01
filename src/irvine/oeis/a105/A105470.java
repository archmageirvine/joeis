package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A105470 a(n)=1 if there is number of the form 6k+3 with prime(n) &lt;= 6k+3 &lt;= prime(n+1), otherwise 0.
 * @author Gregory Morse
 */
public class A105470 extends Combiner {

  /** Construct the sequence. */
  public A105470() {
    super(1, new A000040(), new A000040().skip(), (p, q) -> p.add((9 - p.mod(6)) % 6).compareTo(q) <= 0 ? Z.ONE : Z.ZERO);
  }
}
