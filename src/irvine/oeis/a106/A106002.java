package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A106002 a(n)=1 if there is a number of the form 6k+3 such that prime(n) &lt; 6k+3 &lt; prime(n+1), otherwise 0.
 * @author Gregory Morse
 */
public class A106002 extends Combiner {

  /** Construct the sequence. */
  public A106002() {
    super(1, new A000040(), new A000040().skip(), (p, q) -> p.add(6 - (p.add(3).mod(6))).compareTo(q) < 0 ? Z.ONE : Z.ZERO);
  }
}
