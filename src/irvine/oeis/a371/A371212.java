package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A371212 Number of ordered factorizations of n into factors &gt; 4.
 * @author Gregory Morse
 */
public class A371212 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A371212() {
    super(n -> n.compareTo(Z.valueOf(4)) > 0 ? Z.NEG_ONE : Z.ZERO);
  }
}
