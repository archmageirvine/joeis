package irvine.oeis.a140;

/**
 * A140103 Term-by-term sums of A140101 and A140100; also, equals the complement of A140102, which is the term-by-term differences of A140101 and A140100, where A140101 is the complement of A140100.
 * @author Gregory Morse
 */
public class A140103 extends A140100 {

  /** Construct the sequence. */
  public A140103() {
    super(1, (x, y) -> x + y);
  }
}
