package irvine.oeis.a122;

/**
 * A122818 Terms in A122811 that differ from corresponding term in A122376.
 * @author Gregory Morse
 */
public class A122818 extends DivisorSignatureComparison {

  /** Construct the sequence. */
  public A122818() {
    super(new A122811(), new A122376());
  }
}
