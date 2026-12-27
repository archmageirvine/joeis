package irvine.oeis.a237;

/**
 * A237750 Number of partitions of n having depth 2; see Comments.
 * @author Gregory Morse
 */
public class A237750 extends A237685 {

  /** Construct the sequence. */
  public A237750() {
    super(d -> d == 2);
  }
}
