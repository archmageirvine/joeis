package irvine.oeis.a023;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A023945 Theta series of laminated lattice LAMBDA_23.
 * @author Gregory Morse
 */
public class A023945 extends EtaProductSumSequence {

  // After multiplication by theta_3(q^2), both sides have weight 12, level 8 and trivial character.
  // The eta basis has successive orders at infinity. Compare through the Sturm bound 12
  // with the one-vector section of the Leech lattice (Leech shells are spherical 11-designs).

  /** Construct the sequence. */
  public A023945() {
    super(0, 1, new int[] {0, 2, 3, 4, 5, 6, 7, 8, 9, 10}, new long[] {1, 93104, 6476800, 129665536, 1164787712L, 5449932800L, 13559922688L, 16693657600L, 7813988352L, 602931200},
      "[2,-46;4,115;8,-46]",
      "[2,-38;4,91;8,-30]",
      "[2,-34;4,79;8,-22]",
      "[2,-30;4,67;8,-14]",
      "[2,-26;4,55;8,-6]",
      "[2,-22;4,43;8,2]",
      "[2,-18;4,31;8,10]",
      "[2,-14;4,19;8,18]",
      "[2,-10;4,7;8,26]",
      "[2,-6;4,-5;8,34]");
  }
}
