package irvine.oeis.a345;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A345439 Consider the Eisenstein integers x + y*omega, x and y rational integers, represented as the cells of an hexagonal grid; draw a hexagonal spiral as in A345435; a(n) is the norm x^2-x*y+y^2 of the Eisenstein integer in the n-th cell of the spiral.
 * @author Gregory Morse
 */
public class A345439 extends LambdaSequence {

  /** Construct the sequence. */
  public A345439() {
    super(n -> Z.valueOf(EisensteinSpiral.point(n).norm()));
  }
}
