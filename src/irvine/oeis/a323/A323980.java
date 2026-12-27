package irvine.oeis.a323;

/**
 * A323980 Expansion of determinant of 24 X 24 matrix M_{u,v} = q^(inv(u*v^-1)) where u, v in S_4 and inv is number of inversions.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A323980 extends A323977 {

  /** Construct the sequence. */
  public A323980() {
    // The OEIS formula and data index only the even powers of q.
    super(1, 36, 3, 8, 6, 2);
  }
}
