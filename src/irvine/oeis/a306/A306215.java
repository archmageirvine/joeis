package irvine.oeis.a306;

/**
 * A306215 a(n) gives the length of A306211 after n generations.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A306215 extends RunAppendStatistics {

  /** Construct the sequence. */
  public A306215() {
    super(1, Mode.LENGTH);
  }
}
