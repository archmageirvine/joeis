package irvine.oeis.a023;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A023939 Theta series of laminated lattice LAMBDA_17.
 * @author Gregory Morse
 */
public class A023939 extends EtaProductSumSequence {

  // After multiplication by theta_3(q^2), both sides have weight 9, level 8 and character (-4/.).
  // The eta basis has successive orders at infinity. Compare through the Sturm bound 9
  // with the section of the Leech lattice perpendicular to sqrt(2) E7.

  /** Construct the sequence. */
  public A023939() {
    super(0, 1, new int[] {0, 2, 3, 4, 5, 6, 7, 8}, new long[] {1, 5312, 98304, 779776, 2424832, 3457024, 1048576, 65536},
      "[2,-34;4,85;8,-34]",
      "[2,-26;4,61;8,-18]",
      "[2,-22;4,49;8,-10]",
      "[2,-18;4,37;8,-2]",
      "[2,-14;4,25;8,6]",
      "[2,-10;4,13;8,14]",
      "[2,-6;4,1;8,22]",
      "[2,-2;4,-11;8,30]");
  }
}
