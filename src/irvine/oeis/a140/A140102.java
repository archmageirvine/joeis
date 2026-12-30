package irvine.oeis.a140;

/**
 * A140102 Term-by-term differences of A140101 and A140100; also, equals the complement of A140103, which is the term-by-term sums of A140101 and A140100, where A140101 is the complement of A140100.
 * @author Gregory Morse
 */
public class A140102 extends A140100 {

  /** Construct the sequence. */
  public A140102() {
    super(0, (x, y) -> y - x);
  }
}
