package irvine.oeis.a162;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A162506 Convergent of an infinite product, a*b*c,...; a = [1,1,1,...], b = [1,0,2,0,2,0,2,...], c = [1,0,0,3,0,0,3,0,0,3,...],...
 * @author Gregory Morse
 */
public class A162506 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A162506() {
    super(0, new Term[] {new Term(1, 0, 1, -1)}, new Term[] {new Term(1, 0, -1)});
    setOffset(1);
  }
}
