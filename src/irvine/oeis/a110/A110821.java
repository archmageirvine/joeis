package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007416;

/**
 * A110821 SuperRefactorable numbers: m=A005179(n) such that k=m/n is an integer.
 * @author Gregory Morse
 */
public class A110821 extends FilterSequence {

  /** Construct the sequence. */
  public A110821() {
    super(1, new A007416(), k -> k.mod(Functions.SIGMA0.z(k)).isZero());
  }
}
