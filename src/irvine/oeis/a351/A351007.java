package irvine.oeis.a351;

/**
 * A351007 Number of even-length integer partitions of n into parts that are alternately unequal and equal.
 * @author Gregory Morse
 */
public class A351007 extends A351003 {

  /** Construct the sequence. */
  public A351007() {
    super(Gap.POSITIVE, Gap.ZERO, Length.EVEN);
  }
}
