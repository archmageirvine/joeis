package irvine.oeis.a237;

/**
 * A237978 Number of partitions of n having depth 3; see Comments.
 * @author Gregory Morse
 */
public class A237978 extends A237685 {

  /** Construct the sequence. */
  public A237978() {
    super(d -> d == 3);
  }
}
