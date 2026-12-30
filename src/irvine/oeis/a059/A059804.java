package irvine.oeis.a059;

import irvine.math.function.Functions;

/**
 * A059804 Consider the line segment in R^n from the origin to the point v=(2,3,5,7,11,...) with prime coordinates; let d = squared distance to this line from the closest point of Z^n (excluding the endpoints). Sequence gives d times v.v.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A059804 extends A059774 {

  @Override
  protected int coordinate(final int k) {
    return Functions.PRIME.i(k);
  }
}
