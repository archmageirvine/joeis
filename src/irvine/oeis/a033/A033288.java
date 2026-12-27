package irvine.oeis.a033;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A033288 Theta series of 20-dimensional lattice L_20 with group 2.M_22.2.
 * @author Gregory Morse
 */
public class A033288 extends EtaProductSumSequence {

  // Let U = eta(q)eta(q^7), V = U(q^2), F = U^2/V + 4V^2/U and G = U^3.
  // F is the theta series of x^2+xy+2y^2. The lattice theta series equals
  // F^10 - 20 F^7 G - 280 F G^3 by checking the Gram form through the
  // weight 10, level 7 Sturm bound 6. Expand in eta products below.

  /** Construct the sequence. */
  public A033288() {
    super(0, 1, new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, new long[] {1, 20, 160, 680, 7840, 78848, 430080, 1392640, 2621440, 2621440, 1048576},
      "[1,20;2,-10;7,20;14,-10]",
      "[1,17;2,-7;7,17;14,-7]",
      "[1,14;2,-4;7,14;14,-4]",
      "[1,11;2,-1;7,11;14,-1]",
      "[1,8;2,2;7,8;14,2]",
      "[1,5;2,5;7,5;14,5]",
      "[1,2;2,8;7,2;14,8]",
      "[1,-1;2,11;7,-1;14,11]",
      "[1,-4;2,14;7,-4;14,14]",
      "[1,-7;2,17;7,-7;14,17]",
      "[1,-10;2,20;7,-10;14,20]");
  }
}
