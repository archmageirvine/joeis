package irvine.oeis.a356;

import irvine.oeis.triangle.ExpulsionArrayDiagonal;

/**
 * A356376 Main diagonal of the LORO variant of the array A035486; this is one of eight such sequences discussed in A007063.
 * @author Gregory Morse
 */
public class A356376 extends ExpulsionArrayDiagonal {

  /** Construct the sequence. */
  public A356376() {
    super(true, false, true);
  }
}
