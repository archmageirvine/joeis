package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112046 a(n) = the least k &gt;= 1 for which the Jacobi symbol J(k,2n+1) is not +1 (thus is either 0 or -1).
 * @author Gregory Morse
 */
public class A112046 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112046() {
    super(1, new A112049(), Functions.PRIME::z);
  }
}
