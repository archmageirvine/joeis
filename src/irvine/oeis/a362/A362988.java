package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a003.A003418;
import irvine.oeis.a034.A034386;

/**
 * A362988 a(n) = lcm({i, i = 1..n}) / Product_{2 &lt;= p &lt; n, p prime} p.
 * @author Gregory Morse
 */
public class A362988 extends Combiner {

  /** Construct the sequence. */
  public A362988() {
    super(0, new A003418(), new PrependSequence(new A034386(), Z.ONE), Z::divide);
  }
}
