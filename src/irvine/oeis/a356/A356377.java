package irvine.oeis.a356;

import irvine.oeis.triangle.ExpulsionArrayDiagonal;

/**
 * A356377 Main diagonal of the ROLI variant of the array A035486; this is one of eight such sequences discussed in A007063.
 * @author Gregory Morse
 */
public class A356377 extends ExpulsionArrayDiagonal {

  /** Construct the sequence. */
  public A356377() {
    super(false, true, true);
  }
}
