package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A371213 Number of ordered factorizations of n into factors &gt; 5.
 * @author Gregory Morse
 */
public class A371213 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A371213() {
    super(n -> n.compareTo(Z.valueOf(5)) > 0 ? Z.NEG_ONE : Z.ZERO);
  }
}
