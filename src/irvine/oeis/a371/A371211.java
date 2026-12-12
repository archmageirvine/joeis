package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A371211 Number of ordered factorizations of n into factors &gt; 3.
 * @author Gregory Morse
 */
public class A371211 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A371211() {
    super(n -> n.compareTo(Z.valueOf(3)) > 0 ? Z.NEG_ONE : Z.ZERO);
  }
}
