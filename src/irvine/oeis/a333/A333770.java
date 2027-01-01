package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333770 Smallest palindromic number &gt;= 3^n.
 * @author Gregory Morse
 */
public class A333770 extends LambdaSequence {

  /** Construct the sequence. */
  public A333770() {
    super(0, n -> Functions.NEXT_PALINDROME.z(Z.THREE.pow(n)));
  }
}
