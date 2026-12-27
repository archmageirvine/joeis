package irvine.oeis.a047;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A047628 Theta series of 14-dimensional lattice Kappa_{14} with minimal norm 4.
 * @author Gregory Morse
 */
public class A047628 extends EtaProductSumSequence {

  // The eta quotients and theta series have weight 7, level 18 and character (-3/.).
  // Use basis elements with cusp orders j at infinity and 21-j at 1/9. Match
  // through Sturm bound 21 using 576 cosets of six scaled A2 blocks and one
  // further A2 block of minimum 12.

  /** Construct the sequence. */
  public A047628() {
    super(0, 1, new int[] {0, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 21},
      new long[] {1, 1242, 11902, 72252, 251640, 676056, 1284336, 2232954, 2647016, 4101840, 3158784, 5432384, 1280448, 5342976, -685824, 3193344, -635904, 600064, -8192},
      "[3,-14;6,7;9,42;18,-21]",
      "[3,-12;6,5;9,36;18,-15]",
      "[3,-11;6,4;9,33;18,-12]",
      "[3,-10;6,3;9,30;18,-9]",
      "[3,-9;6,2;9,27;18,-6]",
      "[3,-8;6,1;9,24;18,-3]",
      "[3,-7;9,21]",
      "[3,-6;6,-1;9,18;18,3]",
      "[3,-5;6,-2;9,15;18,6]",
      "[3,-4;6,-3;9,12;18,9]",
      "[3,-3;6,-4;9,9;18,12]",
      "[3,-2;6,-5;9,6;18,15]",
      "[3,-1;6,-6;9,3;18,18]",
      "[6,-7;18,21]",
      "[3,1;6,-8;9,-3;18,24]",
      "[3,2;6,-9;9,-6;18,27]",
      "[3,3;6,-10;9,-9;18,30]",
      "[3,4;6,-11;9,-12;18,33]",
      "[3,7;6,-14;9,-21;18,42]");
  }
}
