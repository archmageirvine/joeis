package irvine.oeis.a322;

import irvine.math.z.Binomial;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322624 a(n) = [x^n*y^n/(2*n)!] = (cosh(x)*cosh(y) + sinh(x) + sinh(y)) / (1 - sinh(x)*sinh(y)), for n &gt;= 0.
 * @author Gregory Morse
 */
public class A322624 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A322624() {
    super(0, new A322195(), (n, v) -> v.multiply(Binomial.binomial(2L * n, n)));
  }
}
