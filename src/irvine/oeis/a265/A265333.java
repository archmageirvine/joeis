package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A265333 Characteristic function for A265334: a(n) = 1 if n &gt;= k! but &lt; 2*k! for some k, 0 otherwise.
 * @author Gregory Morse
 */
public class A265333 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A265333() {
    super(0, new A001477(), n -> Z.ONE.equals(ZUtils.factorialBaseList(n).stream().findFirst().orElse(Z.ZERO)) ? Z.ONE : Z.ZERO);
  }
}
