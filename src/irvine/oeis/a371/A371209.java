package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A371209 Number of ordered factorizations of n into factors &gt; 2.
 * @author Gregory Morse
 */
public class A371209 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A371209() {
    super(n -> n.compareTo(Z.valueOf(2)) > 0 ? Z.NEG_ONE : Z.ZERO);
  }
}
