package irvine.oeis.a122;

/**
 * A122816 Terms in A122810 that differ from corresponding term in A122375.
 * @author Gregory Morse
 */
public class A122816 extends DivisorSignatureComparison {

  /** Construct the sequence. */
  public A122816() {
    super(new A122810(), new A122375());
  }
}
